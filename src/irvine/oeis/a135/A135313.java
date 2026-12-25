package irvine.oeis.a135;

import irvine.oeis.recur.EarlyConfluentCounts;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A135313 Triangle of numbers T(n,k) (n&gt;=0, n&gt;=k&gt;=0) of transitive reflexive early confluent binary relations R on n labeled elements where k=max_{x}(|{y : xRy}|), read by rows.
 * @author Gregory Morse
 */
public class A135313 extends LambdaTriangle {

  /** Construct the sequence. */
  public A135313() {
    this(new EarlyConfluentCounts());
  }

  private A135313(final EarlyConfluentCounts c) {
    super(0, c::exact);
  }
}
