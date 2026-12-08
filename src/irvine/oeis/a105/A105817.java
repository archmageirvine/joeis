package irvine.oeis.a105;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.cons.CertifiedDecimalExpansionSequence;
import irvine.oeis.cons.NestedRadical;

/**
 * A105817 Decimal expansion of the Fibonacci nested radical.
 * @author Gregory Morse
 */
public class A105817 extends CertifiedDecimalExpansionSequence {

  /** Construct the sequence. */
  public A105817() {
    super(new NestedRadical(k -> CR.valueOf(Functions.FIBONACCI.z(k))));
  }
}
