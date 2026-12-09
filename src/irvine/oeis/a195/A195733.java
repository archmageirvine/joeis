package irvine.oeis.a195;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.SquarefreeGroupCount;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A195733 Number of groups of order p#, where p# is the n-th primorial.
 * @author Gregory Morse
 */
public class A195733 extends Sequence1 {

  private final Sequence mPrimes = new A000040();
  private final List<Z> mFactors = new ArrayList<>();

  @Override
  public Z next() {
    mFactors.add(mPrimes.next());
    return SquarefreeGroupCount.count(mFactors.toArray(new Z[0]));
  }
}
