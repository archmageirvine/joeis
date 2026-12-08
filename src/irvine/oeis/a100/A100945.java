package irvine.oeis.a100;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.CertifiedDecimalExpansionSequence;
import irvine.oeis.cons.NestedRadical;

/**
 * A100945 Decimal expansion of the nested surd Sqrt[Pi + CubeRoot[Pi + 4thRoot[Pi + 5thRoot[Pi + ...]]]].
 * @author Gregory Morse
 */
public class A100945 extends CertifiedDecimalExpansionSequence {

  /** Construct the sequence. */
  public A100945() {
    super(new NestedRadical(k -> CR.PI, k -> Z.ONE, k -> k + 1, k -> Z.valueOf(k + 3)));
  }
}
