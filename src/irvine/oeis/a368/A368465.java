package irvine.oeis.a368;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.tree.ChristmasTreePattern;

/**
 * A368465 Number of even terms in each row of the iterates of the Christmas tree pattern map (A367508).
 * @author Gregory Morse
 */
public class A368465 extends Sequence1 {

  private final ChristmasTreePattern mPattern = new ChristmasTreePattern();

  @Override
  public Z next() {
    return Z.valueOf(Arrays.stream(mPattern.nextRow()).filter(w -> w.endsWith("0")).count());
  }
}
