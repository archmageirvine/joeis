package irvine.oeis.a166;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a002.A002182;
import irvine.oeis.a004.A004394;

/**
 * A166981 Superabundant numbers (A004394) that are highly composite (A002182).
 * @author Georg Fischer
 */
public class A166981 extends IntersectionSequence {

  /** Construct the sequence. */
  public A166981() {
    super(1, new A004394(), new A002182());
  }
}
