package irvine.oeis.a007;

import irvine.oeis.SquareSumRuns;

/**
 * A007475 a(n) is the smallest positive number such that the sum of A001032(n) consecutive squares starting with a(n)^2 is a square.
 * @author Gregory Morse
 */
public class A007475 extends SquareSumRuns {

  /** Construct the sequence. */
  public A007475() {
    super(false, 1);
  }
}
