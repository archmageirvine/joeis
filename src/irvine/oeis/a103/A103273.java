package irvine.oeis.a103;

import irvine.math.function.Functions;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a061.A061358;

/**
 * A103273 Number of ways of writing prime(n)-1 in the form prime(i)+prime(j).
 * @author Gregory Morse
 */
public class A103273 extends LambdaSequence {

  /** Construct the sequence. */
  public A103273() {
    this(DirectSequence.forceCreate(0, new A061358()));
  }

  private A103273(final DirectSequence a061358) {
    super(1, n -> a061358.a(Functions.PRIME.z(n).subtract(1)));
  }
}
