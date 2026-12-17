package irvine.oeis.a006;

/**
 * A006619 Zarankiewicz's problem for n X (n+2) binary matrices: a(n) is the least number of ones that forces an all-ones 2 X 4 submatrix.
 * @author Sean A. Irvine
 */
public class A006619 extends A006614 {

  {
    setOffset(2);
  }

  @Override
  protected int init() {
    return 1;
  }

  @Override
  protected int cols() {
    return mN + 2;
  }
}

