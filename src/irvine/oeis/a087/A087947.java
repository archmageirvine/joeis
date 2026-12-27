package irvine.oeis.a087;

/**
 * A087947 Sum of successive remainders in computing Euclidean algorithm for (1, 1/sqrt(-n)) has real and imaginary parts equal.
 * Uses exact arithmetic in Q(sqrt(n)).
 * @author Sean A. Irvine
 */
public class A087947 extends A087948 {

  @Override
  protected boolean negativeBranch() {
    return false;
  }
}
