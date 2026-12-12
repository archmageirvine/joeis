package irvine.oeis.a289;

import java.util.HashMap;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A289626 Restricted growth sequence transform of A289625, related to the structure of multiplicative group of integers modulo n.
 * @author Gregory Morse
 */
public class A289626 extends Sequence1 {

  private final HashMap<List<Z>, Z> mClasses = new HashMap<>();
  private long mN = 0;

  @Override
  public Z next() {
    return mClasses.computeIfAbsent(A289625.invariantFactors(++mN), k -> Z.valueOf(mClasses.size() + 1L));
  }
}
