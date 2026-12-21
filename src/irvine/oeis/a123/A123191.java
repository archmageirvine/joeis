package irvine.oeis.a123;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A123191 Triangle read by rows: T(n,k) is the coefficient of x^k in the polynomial P[n] defined by P[0]=1, P[1]=x-1, P[n]=(1-x)P[n-1]+xP[n-2] for n&gt;=2. Alternatively, P[n]=-1-(-x)^n-3*Sum((-x)^k,k=1..n-1).
 * @author Gregory Morse
 */
public class A123191 extends LambdaTable {

  /** Construct the sequence. */
  public A123191() {
    super(0, 0, n -> new Integer[] {0, n}, (n, k) -> n == 0 ? Z.ONE : Z.valueOf(k == 0 || k.equals(n) ? 1 : 3).multiply((k & 1) == 0 ? -1 : 1));
  }
}
