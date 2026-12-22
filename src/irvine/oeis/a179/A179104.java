package irvine.oeis.a179;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000796;

/**
 * A179104 A variation on A119505 that gives a limited digit set {2, 3, 4, 5, 6, 7, 8, 9}.
 * @author Gregory Morse
 */
public class A179104 extends LambdaSequence {

  /** Construct the sequence. */
  public A179104() {
    this(DirectSequence.forceCreate(1, new A000796()));
  }

  private A179104(final DirectSequence a000796) {
    super(1, n -> a000796.a(a000796.a(Z.valueOf(n)).add(23)));
  }
}
