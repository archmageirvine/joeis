package irvine.oeis.a166;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a105.A105720;

/**
 * A166708 Squares in A105720.
 * @author Georg Fischer
 */
public class A166708 extends FilterSequence {

  /** Construct the sequence. */
  public A166708() {
    super(1, new A105720(), Z::isSquare);
  }
}
