package irvine.oeis.a364;

import irvine.math.function.Functions;
import irvine.math.group.UnitGroup;
import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A364925 If the Sylow 2-subgroup of the multiplicative group modulo n is isomorphic to the direct product of (C_(2^i))^(e_i) for 1 &lt;= i &lt;= k, where C_m denotes the cyclic group of order m, then a(n) = Product_{i=1..k} prime(i)^(e_i).
 * @author Gregory Morse
 */
public class A364925 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A364925() {
    super(new A000027(), n -> {
      Z product = Z.ONE;
      for (final Z k : UnitGroup.elementaryDivisors(n)) {
        if (k.isEven()) {
          product = product.multiply(Functions.PRIME.z(k.getLowestSetBit()));
        }
      }
      return product;
    });
  }
}
