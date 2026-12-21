package irvine.oeis.a367;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.tree.ChristmasTreePattern;

/**
 * A367726 Row sums of A367562 (iterates of the Christmas tree pattern map, A367508, converted to decimal).
 * @author Gregory Morse
 */
public class A367726 extends Sequence1 {

  private final ChristmasTreePattern mPattern = new ChristmasTreePattern();

  @Override
  public Z next() {
    return Arrays.stream(mPattern.nextRow()).map(w -> new Z(w, 2)).reduce(Z.ZERO, Z::add);
  }
}
