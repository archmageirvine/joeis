package irvine.oeis.a105;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.cons.CertifiedDecimalExpansionSequence;
import irvine.oeis.cons.NestedRadical;

/**
 * A105546 Decimal expansion of prime nested radical.
 * @author Gregory Morse
 */
public class A105546 extends CertifiedDecimalExpansionSequence {

  /** Construct the sequence. */
  public A105546() {
    super(new NestedRadical(k -> CR.valueOf(Functions.PRIME.z(k))));
  }
}
