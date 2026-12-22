package irvine.oeis.a192;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A192835 Molecular topological indices of the odd graphs.
 * @author Gregory Morse
 */
public class A192835 extends LambdaSequence {

  /** Construct the sequence. */
  public A192835() {
    super(1, n ->
      (Z.valueOf(n).compareTo(Z.TWO) < 0) ? Z.ZERO : Functions.BINOMIAL.z(Z.TWO.multiply(n).subtract(1),
        Z.valueOf(n)).multiply(n).multiply(Integers.SINGLETON.sum(1, Z.valueOf(n)
        .subtract(1).longValueExact(), i -> Functions.BINOMIAL.z(Z.valueOf(n).subtract(1), Z.valueOf(i))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(i))).multiply(Z.TWO
        .multiply(i).min(Z.valueOf(n).subtract(i).multiply(2).subtract(1)))).add(n)));
  }
}
