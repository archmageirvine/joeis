package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LudicSieve;

/**
 * A302035 a(1) = 0, for n &gt; 1, a(n) = A001511(A260739(n)); Number of instances of (the smallest) Ludic factor A272565(n) in n.
 * A272565(n) in n.
 * @author Gregory Morse
 */
public class A302035 extends LambdaSequence {

  /** Construct the sequence. */
  public A302035() {
    this(new LudicSieve());
  }

  private A302035(final LudicSieve sieve) {
    super(1, n -> Z.valueOf(n == 1 ? 0 : sieve.position(Z.valueOf(n))[1].getLowestSetBit() + 1));
  }
}
