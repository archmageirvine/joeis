package irvine.oeis.a257;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.CertifiedDecimalExpansionSequence;
import irvine.oeis.cons.NestedRadical;

/**
 * A257578 Continued square root map applied to fourth powers: 1, 2^4, 3^4, 4^4, ...
 * @author Gregory Morse
 */
public class A257578 extends CertifiedDecimalExpansionSequence {

  /** Construct the sequence. */
  public A257578() {
    super(new NestedRadical(k -> CR.valueOf(Z.valueOf(k).pow(4))));
  }
}
