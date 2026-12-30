package irvine.oeis.a196;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A196774
 * @author Gregory Morse
 */
public class A196774 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A196774() {
    super(0, value(new A196773().getCR()));
  }

  private static CR value(final CR x) {
    return x.sin().subtract(x.inverse());
  }
}
