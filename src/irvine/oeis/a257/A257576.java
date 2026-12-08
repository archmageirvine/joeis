package irvine.oeis.a257;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.CertifiedDecimalExpansionSequence;
import irvine.oeis.cons.NestedRadical;

/**
 * A257576 Continued square root map applied to powers of 2, 1,2,4,8,16,...
 * @author Gregory Morse
 */
public class A257576 extends CertifiedDecimalExpansionSequence {

  /** Construct the sequence. */
  public A257576() {
    super(new NestedRadical(k -> CR.valueOf(Z.ONE.shiftLeft(k - 1))));
  }
}
