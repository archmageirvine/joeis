package irvine.oeis.a261;

import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.EarlyConfluentCounts;

/**
 * A261238 Number of transitive reflexive early confluent binary relations R on 2n labeled elements where max_{x}(|{y:xRy}|)=n.
 * @author Gregory Morse
 */
public class A261238 extends LambdaSequence {

  /** Construct the sequence. */
  public A261238() {
    this(new EarlyConfluentCounts());
  }

  private A261238(final EarlyConfluentCounts c) {
    super(0, n -> c.exact(Math.toIntExact(2 * n), Math.toIntExact(n)));
  }
}
