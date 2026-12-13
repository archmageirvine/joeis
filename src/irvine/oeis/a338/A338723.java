package irvine.oeis.a338;

import irvine.math.function.Functions;
import irvine.oeis.triangle.AlternatingRowSumSequence;

/**
 * A338723 Alternating row sums in triangle A338721.
 * @author Gregory Morse
 */
public class A338723 extends AlternatingRowSumSequence {

  /** Construct the sequence. */
  public A338723() {
    super(1, new A338721(), n -> Functions.TRINV.i(n));
  }
}
