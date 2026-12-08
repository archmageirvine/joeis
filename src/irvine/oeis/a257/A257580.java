package irvine.oeis.a257;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.CertifiedDecimalExpansionSequence;
import irvine.oeis.cons.NestedRadical;

/**
 * A257580 Continued square root map applied to tenth powers: 1, 2^10, 3^10, 4^10, ...
 * @author Gregory Morse
 */
public class A257580 extends CertifiedDecimalExpansionSequence {

  /** Construct the sequence. */
  public A257580() {
    super(new NestedRadical(k -> CR.valueOf(Z.valueOf(k).pow(10))));
  }
}
