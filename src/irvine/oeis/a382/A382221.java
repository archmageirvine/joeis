package irvine.oeis.a382;

import irvine.math.group.PrimitiveRoots;
import irvine.oeis.LambdaSequence;

/**
 * A382221 Products of primitive roots when n is 2, 4, p^k, or 2p^k (with p an odd prime), for all other n the value is defined to be 1.
 * @author Gregory Morse
 */
public class A382221 extends LambdaSequence {

  /** Construct the sequence. */
  public A382221() {
    super(1, n -> new PrimitiveRoots(n).product());
  }
}
