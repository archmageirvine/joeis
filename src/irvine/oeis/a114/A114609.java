package irvine.oeis.a114;

import irvine.math.cr.CR;
import irvine.oeis.a369.A369500;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A114609 Decimal expansion of Sum_{k=-infinity..+infinity} log(2)/(2^(-k/2) + 2^(k/2)).
 * @author Gregory Morse
 */
public class A114609 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A114609() {
    super(1, new A369500().getCR().multiply(CR.LOG2));
  }
}
