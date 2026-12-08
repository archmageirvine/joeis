package irvine.oeis.a171;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a181.A181391;

/**
 * A171895 Number of distinct terms among the first n terms of A181391.
 * @author Gregory Morse
 */
public class A171895 extends AbstractSequence {

  /** Construct the sequence. */
  public A171895() {
    super(1);
  }

  private final Sequence mA = new A181391();
  private final Set<Z> mSeen = new HashSet<>();
  @Override
  public Z next() {
    mSeen.add(mA.next());
    return Z.valueOf(mSeen.size());
  }
}
