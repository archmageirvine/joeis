package irvine.oeis.a390;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.cons.AlgebraicCosineAngle;

/**
 * A390637 Decimal expansion of the second largest dihedral angle, in radians, in a sphenomegacorona (Johnson solid J_88).
 * @author Gregory Morse
 */
public class A390637 extends AlgebraicCosineAngle {

  /** Construct the sequence. */
  public A390637() {
    super(1, Polynomial.create(
      Z.valueOf(-316961430445776575L), Z.valueOf(-580784665299904080L), Z.valueOf(-1095525886862271528L),
      Z.valueOf(-7284536543097238320L), new Z("-9663183202520702340"), new Z("15957217777429568304"),
      new Z("40060741208764305960"), new Z("9918600527585561040"), new Z("-36034933983651744858"),
      new Z("-33126428134418768496"), Z.valueOf(-1822475429326088856L), new Z("12442797810000113904"),
      Z.valueOf(8453051383232766780L), Z.valueOf(2644816755210884496L), Z.valueOf(419734516340536344L),
      Z.valueOf(28411094140326000L), Z.valueOf(490329056390625L)), -0.96875, -0.9375);
  }
}
