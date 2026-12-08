package irvine.oeis.a099;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.CertifiedDecimalExpansionSequence;
import irvine.oeis.cons.NestedRadical;

/**
 * A099879 Decimal expansion of a nested radical: sqrt(1^2 + sqrt(2^2 + sqrt(3^2 + ...
 * @author Gregory Morse
 */
public class A099879 extends CertifiedDecimalExpansionSequence {

  /** Construct the sequence. */
  public A099879() {
    super(new NestedRadical(k -> CR.valueOf(Z.valueOf(k).square())));
  }
}
