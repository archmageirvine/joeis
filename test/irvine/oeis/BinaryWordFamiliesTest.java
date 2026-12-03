package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.a076.A076478;
import irvine.oeis.a119.A119538;
import irvine.oeis.a305.A305490;
import irvine.oeis.a305.A305495;
import irvine.oeis.a305.A305496;
import irvine.oeis.a341.A341256;
import irvine.oeis.a341.A341257;
import irvine.oeis.a341.A341334;
import irvine.oeis.a342.A342732;
import irvine.oeis.a342.A342733;
import irvine.oeis.a342.A342734;
import irvine.oeis.a342.A342798;
import irvine.oeis.a342.A342910;
import irvine.oeis.a344.A344166;
import irvine.oeis.a346.A346305;
import junit.framework.TestCase;

/**
 * Check word orders, morphism limits, and ordinal positions.
 * @author Gregory Morse
 */
public class BinaryWordFamiliesTest extends TestCase {

  public void testMorphismAndPositions() {
    String word = "1";
    final String[] images = {"120", "110", "100"};
    for (int n = 0; n < 8; ++n) {
      final StringBuilder next = new StringBuilder();
      for (int k = 0; k < word.length(); ++k) {
        next.append(images[word.charAt(k) - '0']);
      }
      word = next.toString();
    }
    final A305490 fixedPoint = new A305490();
    final A305495 zeroes = new A305495();
    final A305496 twos = new A305496();
    for (int k = 0; k < word.length(); ++k) {
      final int digit = word.charAt(k) - '0';
      assertEquals(Z.valueOf(digit), fixedPoint.next());
      if (digit == 0) {
        assertEquals(Z.valueOf(k + 1), zeroes.next());
      } else if (digit == 2) {
        assertEquals(Z.valueOf(k + 1), twos.next());
      }
    }
  }

  public void testArithmeticMorphism() {
    final List<Integer> expected = new ArrayList<>();
    expected.add(0);
    final A119538 word = new A119538();
    for (int k = 0; k < 1000; ++k) {
      final int parent = expected.get(k / 3);
      if (k > 0) {
        expected.add(k % 3 == 0 ? parent : (k % 3 == 1 ? parent + 1 : 2 * parent + 2));
      }
      assertEquals(Z.valueOf(expected.get(k)), word.next());
    }
  }

  public void testInducedOrder() {
    final A341334 concat = new A341334();
    final Sequence encoded = A341334.words();
    final A342732 balanced = new A342732();
    final A342733 moreOnes = new A342733();
    final A342734 moreZeros = new A342734();
    final List<String> words = new ArrayList<>();
    words.add("");
    int zeroRank = 0;
    int oneRank = 0;
    for (int n = 1; n <= 2000; ++n) {
      final boolean zero = n % 3 == 1;
      final String word = zero ? "0" + words.get(zeroRank++) : "1" + words.get(oneRank++);
      words.add(word);
      assertEquals("1" + word, encoded.next().toString(2));
      int excess = 0;
      for (int k = 0; k < word.length(); ++k) {
        final int digit = word.charAt(k) - '0';
        assertEquals(Z.valueOf(digit), concat.next());
        excess += 2 * digit - 1;
      }
      assertEquals(Z.valueOf(n), (excess == 0 ? balanced : (excess > 0 ? moreOnes : moreZeros)).next());
    }
  }

  public void testPalindromesAndChampernowne() {
    final String[] first = {"0", "1", "00", "01", "10", "000", "001", "11", "010", "0000",
      "100", "0001", "011", "101", "0010", "00000", "110", "0100", "00001", "1000"};
    final Sequence words = A342910.words();
    final A344166 palindromes = new A344166();
    for (int k = 0; k < first.length; ++k) {
      assertEquals("1" + first[k], words.next().toString(2));
      if (first[k].contentEquals(new StringBuilder(first[k]).reverse())) {
        assertEquals(Z.valueOf(k + 1), palindromes.next());
      }
    }
    final A346305 endpoints = new A346305();
    final A076478 champernowne = new A076478();
    for (int n = 1; n <= 500; ++n) {
      final String word = Integer.toBinaryString(n + 1).substring(1);
      for (int k = 0; k < word.length(); ++k) {
        assertEquals(Z.valueOf(word.charAt(k) - '0'), champernowne.next());
      }
      if (word.startsWith("1") && word.endsWith("1")) {
        assertEquals(Z.valueOf(n), endpoints.next());
      }
    }
  }

  public void testColexicographicOrder() {
    final Sequence words = A341256.words();
    final A341257 palindromes = new A341257();
    for (int n = 1; n <= 2000; ++n) {
      final String lex = Integer.toBinaryString(n + 1).substring(1);
      final String colex = new StringBuilder(lex).reverse().toString();
      assertEquals("1" + colex, words.next().toString(2));
      if (lex.equals(colex)) {
        assertEquals(Z.valueOf(n), palindromes.next());
      }
    }
  }

  public void testReversalRanks() {
    final A342798 ranks = new A342798();
    final List<String> words = new ArrayList<>();
    words.add("");
    int zeroRank = 0;
    int oneRank = 0;
    for (int n = 1; n <= 3000; ++n) {
      words.add(n % 3 == 0 ? "1" + words.get(oneRank++) : "0" + words.get(zeroRank++));
    }
    for (int n = 1; n <= 100; ++n) {
      final String reverse = new StringBuilder(words.get(n)).reverse().toString();
      assertEquals(Z.valueOf(words.indexOf(reverse)), ranks.next());
    }
  }
}
