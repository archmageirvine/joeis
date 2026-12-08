package irvine.oeis.a099;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.cons.CertifiedDecimalExpansionSequence;
import irvine.oeis.cons.NestedRadical;

/**
 * A099876 Decimal expansion of a nested radical: sqrt(1! + sqrt(2! + sqrt(3! + ...
 * @author Gregory Morse
 */
public class A099876 extends CertifiedDecimalExpansionSequence {

  /** Construct the sequence. */
  public A099876() {
    super(new NestedRadical(k -> CR.valueOf(Functions.FACTORIAL.z(k)), k -> Z.ONE, k -> 2,
      k -> Functions.FACTORIAL.z(k).multiply(3)));
  }
}
