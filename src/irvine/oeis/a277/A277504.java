package irvine.oeis.a277;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A277504 Array read by descending antidiagonals: T(n,k) is the number of unoriented strings with n beads of k or fewer colors.
 * @author Gregory Morse
 */
public class A277504 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A277504() {
    super(0, 0, 0, -1, (n, k) -> new Q(Z.valueOf(k).pow(n)).add(new Q(Z.valueOf(k)).pow(new Q(n, 2).ceiling().longValueExact())).divide(2).toZ());
  }
}
