package irvine.oeis.a213;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A213936 Number triangle with entry a(n,k), n&gt;=1, m=1, 2, ..., n, giving the number of representative necklaces with n beads (C_n symmetry) corresponding to the color multinomial  c[1]^k*c[2]*...*c[n+1-k].
 * @author Gregory Morse
 */
public class A213936 extends LambdaTable {

  /** Construct the sequence. */
  public A213936() {
    super(1, 1, n -> new Integer[] {1, n}, (n, k) -> k.equals(n) ? Z.ONE : Functions.FACTORIAL.z(n - 1)
            .divide(Functions.FACTORIAL.z(k)));
  }
}
