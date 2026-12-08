package irvine.oeis.a257;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.CertifiedDecimalExpansionSequence;
import irvine.oeis.cons.NestedRadical;

/**
 * A257579 Continued square root map applied to fifth powers: 1, 2^5, 3^5, 4^5, ...
 * @author Gregory Morse
 */
public class A257579 extends CertifiedDecimalExpansionSequence {

  /** Construct the sequence. */
  public A257579() {
    super(new NestedRadical(k -> CR.valueOf(Z.valueOf(k).pow(5))));
  }
}
