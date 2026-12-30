package irvine.oeis.a332;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A332505 Decimal expansion of the number u in [0,2 Pi] such that snc(u) = Pi, where snc is the sine-normal-to-cosine function; see A332500.
 * @author Gregory Morse
 */
public class A332505 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A332505() {
    super(1, CR.PI.add(new A332504().getCR()));
  }
}
