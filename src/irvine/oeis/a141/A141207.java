package irvine.oeis.a141;

/**
 * A141207 Let sequences X and Y consist of the least positive integers such that 2X+Y is the complement of X and X+Y is the complement of Y, starting with X(1)=1 and Y(1)=1; then this sequence equals X+Y, while X=A141204, 2X+Y=A141205, Y=A141206.
 * @author Gregory Morse
 */
public class A141207 extends A141204 {

  /** Construct the sequence. */
  public A141207() {
    super((x, y) -> x + y);
  }
}
