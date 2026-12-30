package irvine.oeis.a218;

import irvine.math.z.Z;

/**
 * A218786 The sizes of the "tendrils" (finite side-trees sprouting at A213730, A218787) of infinite beanstalk (A179016).
 * @author Gregory Morse
 */
public class A218786 extends A218787 {

  @Override
  public Z next() {
    return Z.valueOf(nextTree().bitLength() / 2);
  }
}
