package irvine.oeis.a156;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A156875 Number of safe primes &lt;= n.
 * @author Gregory Morse
 */
public class A156875 extends LambdaSequence {

  /** Construct the sequence. */
  public A156875() {
    this(DirectSequence.forceCreate(0, new A156659()));
  }

  private A156875(final DirectSequence a156659) {
    super(1, n -> Integers.SINGLETON.sum(1, n, k -> a156659.a(Z.valueOf(k))));
  }
}
