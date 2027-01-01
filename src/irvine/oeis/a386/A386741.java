package irvine.oeis.a386;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A386741 Decimal expansion of the volume of a hebesphenomegacorona with unit edges.
 * @author Gregory Morse
 */
public class A386741 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A386741() {
    super(1, Polynomial.create(
      Z.valueOf(2693461945329L),
      Z.ZERO,
      Z.valueOf(132615435213216L),
      Z.ZERO,
      Z.valueOf(-22211277300912896L),
      Z.ZERO,
      Z.valueOf(-8337259437908852736L),
      Z.ZERO,
      new Z("366229890219212144640"),
      Z.ZERO,
      new Z("-3065290664181478981632"),
      Z.ZERO,
      new Z("8973584611317745975296"),
      Z.ZERO,
      new Z("-8432333285523990773760"),
      Z.ZERO,
      new Z("3596480447590271287296"),
      Z.ZERO,
      new Z("-722445512980071186432"),
      Z.ZERO,
      new Z("47330370277129322496")), CR.valueOf(2.875), CR.THREE);
  }
}
