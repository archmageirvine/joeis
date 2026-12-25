package irvine.oeis.a145;

import irvine.oeis.recur.ScaledHarmonicNumerator;

/**
 * A145662 a(n) = numerator of polynomial of genus 1 and level n for m = 5 = A[1,n](5).
 * @author Gregory Morse
 */
public class A145662 extends ScaledHarmonicNumerator {

  /** Construct the sequence. */
  public A145662() {
    super(5);
  }
}
