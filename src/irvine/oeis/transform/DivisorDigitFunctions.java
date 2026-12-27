package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Divisor statistics involving binary representations, digit sums, or middle divisors.
 * @author Gregory Morse
 */
public final class DivisorDigitFunctions {

  private DivisorDigitFunctions() { }

  /**
   * Count divisors that begin the binary representation of some larger divisor.
   * @param n positive integer
   * @param includeOne include the divisor 1
   * @return count of prefix divisors
   */
  public static int prefixCount(final long n, final boolean includeOne) {
    final Z[] d = Jaguar.factor(n).divisorsSorted();
    final String[] words = new String[d.length];
    for (int k = 0; k < d.length; ++k) {
      words[k] = d[k].toString(2);
    }
    int count = 0;
    for (int k = includeOne ? 0 : 1; k < d.length; ++k) {
      for (int j = k + 1; j < d.length; ++j) {
        if (words[j].startsWith(words[k])) {
          ++count;
          break;
        }
      }
    }
    return count;
  }

  /**
   * Find the largest proper divisor that begins the binary numeral.
   * @param n integer greater than one
   * @return largest prefix
   */
  public static Z largestPrefix(final long n) {
    final String word = Long.toBinaryString(n);
    final Z[] d = Jaguar.factor(n).divisorsSorted();
    for (int k = d.length - 2; k >= 0; --k) {
      if (word.startsWith(d[k].toString(2))) {
        return d[k];
      }
    }
    return Z.ONE;
  }

  /**
   * Test whether every divisor occurs as a binary substring.
   * @param n positive integer
   * @return whether the numeral contains all the divisor numerals
   */
  public static boolean containsAll(final long n) {
    final String word = Long.toBinaryString(n);
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (!word.contains(d.toString(2))) {
        return false;
      }
    }
    return true;
  }

  /**
   * Check that every nontrivial divisor has even binary weight.
   * @param n positive integer
   * @return whether all divisors greater than one satisfy the condition
   */
  public static boolean allEvenWeight(final long n) {
    for (final Z p : Jaguar.factor(n).divisors()) {
      if (!p.isOne() && (p.bitCount() & 1) != 0) {
        return false;
      }
    }
    return true;
  }

  /**
   * Count non-overlapping occurrences of the binary divisor count in the binary input.
   * @param n positive integer
   * @return substring count
   */
  public static int divisorCountOccurrences(final long n) {
    final String word = Long.toBinaryString(n);
    final String part = Functions.SIGMA0.z(n).toString(2);
    int count = 0;
    int pos = 0;
    while ((pos = word.indexOf(part, pos)) >= 0) {
      ++count;
      pos += part.length();
    }
    return count;
  }

  /**
   * Count distinct prime divisors that occur as binary substrings.
   * @param n positive integer
   * @return number of matching prime divisors
   */
  public static int primeSubstringCount(final long n) {
    final String word = Long.toBinaryString(n);
    int count = 0;
    for (final Z p : Jaguar.factor(n).toZArray()) {
      if (word.contains(p.toString(2))) {
        ++count;
      }
    }
    return count;
  }

  /**
   * Find the least divisor with the same number of zeros in binary.
   * @param n positive integer
   * @return smallest matching divisor
   */
  public static Z matchingZeroCount(final long n) {
    final int zeros = Long.SIZE - Long.numberOfLeadingZeros(n) - Long.bitCount(n);
    for (final Z d : Jaguar.factor(n).divisorsSorted()) {
      if (d.bitLength() - d.bitCount() == zeros) {
        return d;
      }
    }
    throw new IllegalStateException();
  }

  /**
   * Count the palindromic divisors in binary.
   * @param n positive integer
   * @return number of palindromic divisors
   */
  public static int palindromeCount(final long n) {
    int count = 0;
    for (final Z d : Jaguar.factor(n).divisors()) {
      final String word = d.toString(2);
      if (word.contentEquals(new StringBuilder(word).reverse())) {
        ++count;
      }
    }
    return count;
  }

  /**
   * Test whether all divisors are palindromes in binary.
   * @param n positive integer
   * @return true if every divisor passes
   */
  public static boolean allPalindromic(final Z n) {
    for (final Z d : Jaguar.factor(n).divisors()) {
      final String word = d.toString(2);
      if (!word.contentEquals(new StringBuilder(word).reverse())) {
        return false;
      }
    }
    return true;
  }

  private static boolean runTest(final String word) {
    final Set<Integer> seen = new HashSet<>();
    int start = 0;
    for (int k = 1; k <= word.length(); ++k) {
      if (k == word.length() || word.charAt(k) != word.charAt(start)) {
        if (!seen.add(k - start)) {
          return false;
        }
        start = k;
      }
    }
    return true;
  }

  /**
   * Find the largest divisor having distinct binary run lengths.
   * @param n positive integer
   * @return largest matching divisor
   */
  public static Z distinctRuns(final long n) {
    final Z[] d = Jaguar.factor(n).divisorsSorted();
    for (int k = d.length - 1; k >= 0; --k) {
      if (runTest(d[k].toString(2))) {
        return d[k];
      }
    }
    return Z.ONE;
  }

  /**
   * Test if the divisors realize distinct binary lengths from 1 through tau(n).
   * @param n positive integer
   * @return true for consecutive lengths
   */
  public static boolean consecutiveWidths(final long n) {
    if (Functions.SIGMA0.l(n) != Long.SIZE - Long.numberOfLeadingZeros(n)) {
      return false;
    }
    int width = 0;
    for (final Z d : Jaguar.factor(n).divisorsSorted()) {
      if (d.bitLength() != ++width) {
        return false;
      }
    }
    return true;
  }

  /**
   * Sum the divisors that are binary suffixes.
   * @param n positive integer
   * @return sum
   */
  public static Z suffixSum(final long n) {
    final String word = Long.toBinaryString(n);
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (word.endsWith(d.toString(2))) {
        sum = sum.add(d);
      }
    }
    return sum;
  }

  /**
   * Encode the parity of the sorted divisors as a binary word.
   * @param n positive integer
   * @return parity encoding
   */
  public static Z parityWord(final long n) {
    Z res = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisorsSorted()) {
      res = res.multiply2().add(d.isOdd() ? 1 : 0);
    }
    return res;
  }

  /**
   * List the divisors of 2n whose bits do not overlap its own.
   * @param n positive integer
   * @return sorted qualifying divisors
   */
  public static List<Z> disjointDivisors(final long n) {
    final Z twice = Z.valueOf(n).multiply2();
    final List<Z> found = new ArrayList<>();
    for (final Z d : Jaguar.factor(twice).divisorsSorted()) {
      if (d.and(twice).isZero()) {
        found.add(d);
      }
    }
    return found;
  }

  /**
   * Compute a statistic over divisors of 2n with disjoint binary bits.
   * @param n positive integer
   * @param mode 0 for count, 1 for sum, 2 for largest divisor
   * @return value of the statistic
   */
  public static Z disjointBits(final long n, final int mode) {
    final List<Z> d = disjointDivisors(n);
    return mode == 0 ? Z.valueOf(d.size()) : mode == 1 ? d.stream().reduce(Z.ZERO, Z::add) : d.get(d.size() - 1);
  }

  /**
   * Test whether a composite has divisors of pairwise distinct binary weights.
   * @param n positive integer
   * @return whether it is composite and all the weights differ
   */
  public static boolean uniqueWeights(final long n) {
    final Z[] d = Jaguar.factor(n).divisors();
    if (d.length < 3) {
      return false;
    }
    final Set<Integer> seen = new HashSet<>();
    for (final Z t : d) {
      if (!seen.add(t.bitCount())) {
        return false;
      }
    }
    return true;
  }

  /**
   * List selected middle divisors or their complement.
   * @param n positive integer
   * @param mode 0 for all, 1 for odd, 2 for even, 3 for nonmiddle
   * @return filtered divisors in increasing order
   */
  public static List<Z> middle(final long n, final int mode) {
    final List<Z> found = new ArrayList<>();
    for (final Z d : Jaguar.factor(n).divisorsSorted()) {
      final Z q = Z.valueOf(n).divide(d);
      final boolean middle = d.multiply2().compareTo(q) >= 0 && d.compareTo(q.multiply2()) < 0;
      if (mode == 3 ? !middle : middle && (mode == 0 || (mode == 1) == d.isOdd())) {
        found.add(d);
      }
    }
    return found;
  }

  /**
   * Multiply the middle divisors, returning zero for an empty list.
   * @param n positive integer
   * @return product or 0
   */
  public static Z middleProduct(final long n) {
    final List<Z> d = middle(n, 0);
    return d.isEmpty() ? Z.ZERO : d.stream().reduce(Z.ONE, Z::multiply);
  }

  /**
   * Test whether a pair of divisors has the same decimal digit sum.
   * @param n positive integer
   * @param proper exclude n itself
   * @return whether a duplicate digit sum exists
   */
  public static boolean equalDigitSums(final long n, final boolean proper) {
    final Set<Long> seen = new HashSet<>();
    for (final Z d : Jaguar.factor(n).divisors()) {
      if ((!proper || d.longValueExact() != n) && !seen.add(Functions.DIGIT_SUM.l(d))) {
        return true;
      }
    }
    return false;
  }

  /**
   * List divisors whose binary ones occur only at positions set in n.
   * @param n positive integer
   * @return sorted list of divisors
   */
  public static List<Z> containedDivisors(final long n) {
    final Z value = Z.valueOf(n);
    final List<Z> found = new ArrayList<>();
    for (final Z d : Jaguar.factor(n).divisorsSorted()) {
      if (value.and(d).equals(d)) {
        found.add(d);
      }
    }
    return found;
  }
}
