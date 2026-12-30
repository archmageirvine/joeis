package irvine.oeis.a038;

import irvine.math.z.Z;
import irvine.oeis.Sequence;

/**
 * A038384 Number of perifusenes with one internal vertex.
 * @author Gregory Morse
 */
public class A038384 extends A038381 {

  private final Sequence mUnbranched = new A038382();

  @Override
  public Z next() {
    return super.next().subtract(mUnbranched.next());
  }
}
