package irvine.oeis.a239;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a078.A078972;

/**
 * A239585 Prime factor &lt;= other prime factor of n-th brilliant number, cf. A078972.
 * @author Gregory Morse
 */
public class A239585 extends Sequence1 {

  private A078972 mBrilliant;

  @Override
  public Z next() {
    if (mBrilliant == null) {
      mBrilliant = new A078972();
    }
    return Functions.LPF.z(mBrilliant.next());
  }
}
