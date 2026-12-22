package irvine.oeis.a130;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A130754 A folded back triangular sequence of the binomial / Pascal's triangle A007318: half of the sequence is taken and doubled except for the odd middle terms which remain the same.
 * @author Gregory Morse
 */
public class A130754 extends LambdaTable {

  /** Construct the sequence. */
  public A130754() {
    super(1, 0, r -> new Integer[] {0, Math.floorDiv(r, 2)}, (n, k) ->
      ((Z.valueOf(n).compareTo(Z.ZERO) > 0) && Z.valueOf(k).equals(Z.ZERO)) ? Z.TWO : (Z.valueOf(n)
        .mod(Z.TWO).equals(Z.ZERO) ? Functions.BINOMIAL.z(Z.valueOf(n),
        Z.valueOf(k)) : Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)).multiply(2)));
  }
}
