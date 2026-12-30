package irvine.oeis.a213;

import irvine.math.z.Z;

/**
 * A213726 a(n)=0 if n is in the infinite trunk of the "beanstalk" (i.e., in A179016), otherwise number of terminal nodes (leaves) in that finite branch of the beanstalk.
 * @author Gregory Morse
 */
public class A213726 extends A213725 {

  @Override
  protected Z combine(final Z left, final Z right) {
    return left.add(right);
  }
}
