package irvine.oeis.a180;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A180638 Phan Th\u00e0nh Nam's upper bound on the number of non-relativistic electrons bound to a nucleus of charge n.
 * @author Gregory Morse
 */
public class A180638 extends LambdaSequence {

  /** Construct the sequence. */
  public A180638() {
    super(1, n -> Z.valueOf(n).multiply(155L * 155 * 155).root(3).add(Z.valueOf(n).multiply(61)).divide(50));
  }
}
