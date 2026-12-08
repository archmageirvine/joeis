package irvine.oeis;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.a098.A098548;
import irvine.oeis.a131.A131851;
import irvine.oeis.a306.A306211;
import irvine.oeis.a353.A353709;
import irvine.oeis.a359.A359804;
import irvine.oeis.a361.A361338;
import irvine.oeis.a376.A376198;
import junit.framework.TestCase;

/**
 * Independent checks of several shared sequence generators.
 * @author Gregory Morse
 */
public class FanoutRootSequenceTest extends TestCase {

  private static boolean isPrime(final int n) {
    if (n < 2) {
      return false;
    }
    for (int d = 2; d * d <= n; ++d) {
      if (n % d == 0) {
        return false;
      }
    }
    return true;
  }

  public void testPrimeCompositePermutation() {
    final A376198 sequence = new A376198();
    final HashSet<Integer> used = new HashSet<>();
    int last = 1;
    assertEquals(Z.ONE, sequence.next());
    for (int k = 0; k < 800; ++k) {
      int p = 2;
      while (used.contains(p) || !isPrime(p)) {
        ++p;
      }
      int c = 4;
      while (used.contains(c) || isPrime(c)) {
        ++c;
      }
      last = (last == 1 || isPrime(last) ? p < c : last == 2 * p) ? p : c;
      used.add(last);
      assertEquals(Z.valueOf(last), sequence.next());
    }
  }

  public void testSelectedMultiple() {
    final A359804 sequence = new A359804();
    final HashSet<Integer> used = new HashSet<>();
    int older = 1;
    int previous = 2;
    used.add(older);
    used.add(previous);
    assertEquals(Z.ONE, sequence.next());
    assertEquals(Z.TWO, sequence.next());
    for (int k = 0; k < 350; ++k) {
      int p = 2;
      while (!isPrime(p) || older % p == 0 || previous % p == 0) {
        ++p;
      }
      int t = p;
      while (used.contains(t)) {
        t += p;
      }
      used.add(t);
      assertEquals(Z.valueOf(t), sequence.next());
      assertEquals(Z.valueOf(p), sequence.selectedPrime());
      older = previous;
      previous = t;
    }
  }

  public void testGreedyBits() {
    final A353709 sequence = new A353709();
    final HashSet<Integer> used = new HashSet<>();
    int older = 0;
    int previous = 0;
    for (int k = 0; k < 750; ++k) {
      int t = 0;
      while (used.contains(t) || (older & t) != 0 || (previous & t) != 0) {
        ++t;
      }
      used.add(t);
      assertEquals(Z.valueOf(t), sequence.next());
      older = previous;
      previous = t;
    }
  }

  private static int split(final int n) {
    if (n < 10) {
      return 1 << n;
    }
    final String s = Integer.toString(n);
    int mask = 0;
    for (int k = 1; k < s.length(); ++k) {
      if (k + 1 == s.length() || s.charAt(k) != '0') {
        mask |= split(Integer.parseInt(s.substring(0, k)) * Integer.parseInt(s.substring(k)));
      }
    }
    return mask;
  }

  public void testSplit() {
    final A361338 sequence = new A361338();
    for (int k = 0; k < 1800; ++k) {
      assertEquals(Z.valueOf(Integer.bitCount(split(k))), sequence.next());
    }
  }

  public void testGaussianRealPart() {
    final A131851 sequence = new A131851();
    for (int k = 0; k < 512; ++k) {
      int x = 0;
      int y = 0;
      final String digits = Integer.toBinaryString(k);
      for (int j = 0; j < digits.length(); ++j) {
        final int oldX = x;
        x = digits.charAt(j) - '0' - y;
        y = oldX;
      }
      assertEquals(Z.valueOf(x), sequence.next());
    }
  }

  public void testRunAppend() {
    final A306211 sequence = new A306211();
    final StringBuilder word = new StringBuilder("1");
    while (word.length() < 500) {
      final int old = word.length();
      int at = 0;
      while (at < old) {
        final char letter = word.charAt(at);
        final int previous = at++;
        while (at < old && word.charAt(at) == letter) {
          ++at;
        }
        word.append(at - previous);
      }
    }
    for (int j = 0; j < word.length(); ++j) {
      assertEquals(Z.valueOf(word.charAt(j) - '0'), sequence.next());
    }
  }

  public void testMonotoneGcd() {
    final A098548 sequence = new A098548();
    int older = 2;
    int previous = 3;
    assertEquals(Z.ONE, sequence.next());
    assertEquals(Z.TWO, sequence.next());
    assertEquals(Z.THREE, sequence.next());
    for (int i = 0; i < 128; ++i) {
      int t = previous + 1;
      for (; ; ++t) {
        boolean sharesOlder = false;
        boolean sharesPrevious = false;
        for (int d = 2; d <= previous; ++d) {
          if (t % d == 0) {
            sharesOlder |= older % d == 0;
            sharesPrevious |= previous % d == 0;
          }
        }
        if (sharesOlder && !sharesPrevious) {
          break;
        }
      }
      assertEquals(Z.valueOf(t), sequence.next());
      older = previous;
      previous = t;
    }
  }
}
