package irvine.oeis.a215;

import irvine.math.z.Z;
import irvine.oeis.a000.A000055;

/**
 * A215981 Number of simple unlabeled graphs on n nodes with exactly 1 connected component that is a tree or a cycle.
 * @author Gregory Morse
 */
public class A215981 extends A000055 {

  private int mN = 0;
  {
    super.next();
  }

  /** Construct the sequence. */
  public A215981() {
    super(1);
  }

  @Override
  public Z next() {
    return ++mN < 3 ? super.next() : super.next().add(1);
  }
}
