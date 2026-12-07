package irvine.oeis.a171;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a181.A181391;

/**
 * A171894 1 if A181391(n) is a new value in A181391, otherwise 0.
 * @author Gregory Morse
 */
public class A171894 extends AbstractSequence {

  /** Construct the sequence. */
  public A171894() {
    super(1);
  }

  private final Sequence mA = new A181391();
  private final Set<Z> mSeen = new HashSet<>();
  @Override
  public Z next() {
    return mSeen.add(mA.next()) ? Z.ONE : Z.ZERO;
  }
}
