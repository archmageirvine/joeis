package irvine.oeis.a302;

import irvine.math.function.Functions;
import irvine.math.group.UnitGroup;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A302257 Number of minimal generating sets {x_1, x_2, ..., x_r} of (Z/nZ)* such that Product_{i=1..r} (x_i)^(e_i) == 1 (mod n) implies that (x_i)^(e_i) == 1 (mod n) for 1 &lt;= i &lt;= r. Here (Z/nZ)* is the multiplicative group of integers modulo n.
 * @author Gregory Morse
 */
public class A302257 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A302257() {
    super(new A000027(), n -> UnitGroup.automorphisms(n).multiply(UnitGroup.orderedFactorTuples(n))
      .divide(Functions.FACTORIAL.z(UnitGroup.invariantFactors(n).size())));
  }
}
