package irvine.oeis.a123;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A123349 Square array of Kekul\u00e9 numbers for the mirror-symmetrical chevrons Ch(m,n), read by antidiagonals (m,n &gt;= 0).
 * @author Gregory Morse
 */
public class A123349 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A123349() {
    super(0, 0, 0, -1, (m, n) -> Integers.SINGLETON.sum(0, n, i -> Functions.BINOMIAL.z(Z.valueOf(m).add(i).subtract(1), Z.valueOf(i)).square()));
  }
}
