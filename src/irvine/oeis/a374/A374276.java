package irvine.oeis.a374;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A374276 Number of representations of n by the quadratic form x^2 + 3*x*y + y^2 with 0 &lt;= x &lt;= y.
 * @author Gregory Morse
 */
public class A374276 extends LambdaSequence {

  /** Construct the sequence. */
  public A374276() {
    super(0, n ->
      Integers.SINGLETON.sum(0, Z.valueOf(n).sqrt().longValueExact(), i -> Integers.SINGLETON.sum(i,
        Z.valueOf(n).sqrt().longValueExact(), j -> Z.valueOf(i).square().add(Z.THREE.multiply(i)
        .multiply(j)).add(Z.valueOf(j).square()).equals(Z.valueOf(n)) ? Z.ONE : Z.ZERO)));
  }
}
