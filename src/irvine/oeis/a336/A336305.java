package irvine.oeis.a336;

import irvine.math.function.Functions;
import irvine.oeis.a211.A211343;
import irvine.oeis.triangle.AlternatingRowSumSequence;

/**
 * A336305 Alternating row sums of triangle A211343.
 * @author Gregory Morse
 */
public class A336305 extends AlternatingRowSumSequence {

  /** Construct the sequence. */
  public A336305() {
    super(1, new A211343(), n -> Functions.TRINV.i(n));
  }
}
