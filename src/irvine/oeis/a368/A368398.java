package irvine.oeis.a368;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.tree.ChristmasTreePattern;

/**
 * A368398 Iterates of the Christmas tree pattern map (A367508), where each row is interpreted as a single binary word and converted to decimal.
 * @author Gregory Morse
 */
public class A368398 extends Sequence1 {

  private final ChristmasTreePattern mPattern = new ChristmasTreePattern();

  @Override
  public Z next() {
    return new Z(String.join("", mPattern.nextRow()), 2);
  }
}
