package irvine.oeis.a159;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A159860 The maximum length of a string of identical characters which can be reduced to one character in "n" nested substitution operations, e.g. replace(string, substring, character) such that all shorter strings will also reduce to one character.
 * @author Gregory Morse
 */
public class A159860 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A159860() {
    super(1, 1, 0, "2");
  }

  @Override
  protected Z compute(final int n) {
    return new Q(a(n - 1).add(3), 2).floor().square().negate().add(a(n - 1).add(3).multiply(new Q(a(n - 1).add(3), 2).floor())).subtract(2);
  }
}
