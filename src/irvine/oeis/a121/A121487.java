package irvine.oeis.a121;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A121487 Triangle read by rows: T(n,k) is the number of nondecreasing Dyck paths of semilength n and having abscissa of first return equal to 2k (1&lt;=k&lt;=n). A nondecreasing Dyck path is a Dyck path for which the sequence of the altitudes of the valleys is nondecreasing.
 * @author Gregory Morse
 */
public class A121487 extends LambdaTriangle {

  /** Construct the sequence. */
  public A121487() {
    super(1, 1, 1, (n, k) -> n == 1 ? Z.ONE : Functions.FIBONACCI.z(2L * (n.equals(k) ? n - 1 : n - k) - 1));
  }
}
