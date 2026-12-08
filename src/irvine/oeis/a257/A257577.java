package irvine.oeis.a257;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.CertifiedDecimalExpansionSequence;
import irvine.oeis.cons.NestedRadical;

/**
 * A257577 Continued square root map applied to cubes: 1, 2^3, 3^3, 4^3, ...
 * @author Gregory Morse
 */
public class A257577 extends CertifiedDecimalExpansionSequence {

  /** Construct the sequence. */
  public A257577() {
    super(new NestedRadical(k -> CR.valueOf(Z.valueOf(k).pow(3))));
  }
}
