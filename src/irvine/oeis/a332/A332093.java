package irvine.oeis.a332;

/**
 * A332093 Decimal expansion of Arithmetic-geometric mean AGM(1, 2, 3) defined as limit of the sequence x(n+1) = P(x(n)) with x(0) = (1, 2, 3) and P(a,b,c) = ((a + b + c)/3, sqrt((ab + ac + bc)/3), (abc)^(1/3)).
 * @author Gregory Morse
 */
public class A332093 extends A332091 {

  /** Construct the sequence. */
  public A332093() {
    super(2, 3);
  }
}
