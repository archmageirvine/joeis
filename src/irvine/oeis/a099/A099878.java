package irvine.oeis.a099;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.CertifiedDecimalExpansionSequence;
import irvine.oeis.cons.NestedRadical;

/**
 * A099878 Decimal expansion of a nested radical: Sqrt(1 + CubeRoot(2 + 4thRoot(3 + 5thRoot(4 + ...
 * @author Gregory Morse
 */
public class A099878 extends CertifiedDecimalExpansionSequence {

  /** Construct the sequence. */
  public A099878() {
    super(new NestedRadical(k -> CR.valueOf(k), k -> Z.ONE, k -> k + 1, k -> Z.valueOf(k + 2)));
  }
}
