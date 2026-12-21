package irvine.oeis.a179;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000796;

/**
 * A179103 A variation on A119505 that gives a limited digit set {2, 3, 4, 6, 8}.
 * @author Gregory Morse
 */
public class A179103 extends LambdaSequence {

  /** Construct the sequence. */
  public A179103() {
    this(DirectSequence.forceCreate(1, new A000796()));
  }

  private A179103(final DirectSequence a000796) {
    super(1, n -> a000796.a(a000796.a(Z.valueOf(n)).add(17)));
  }
}
