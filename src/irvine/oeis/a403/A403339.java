package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.oeis.a005.A005153;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A403339 Least positive integer k such that its product with the n-th practical number is no longer practical.
 * @author Gregory Morse
 */
public class A403339 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A403339() {
    super(1, new A005153(), k -> Functions.NEXT_PRIME.z(Functions.SIGMA1.z(k).add(1)));
  }
}
