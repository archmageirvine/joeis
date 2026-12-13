package irvine.oeis.a181;

import irvine.math.function.Functions;
import irvine.oeis.a002.A002322;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A181776 a(n) = lambda(lambda(n)), where lambda(n) is the Carmichael lambda function (A002322).
 * @author Gregory Morse
 */
public class A181776 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A181776() {
    super(new A002322(), Functions.CARMICHAEL_LAMBDA::z);
  }
}
